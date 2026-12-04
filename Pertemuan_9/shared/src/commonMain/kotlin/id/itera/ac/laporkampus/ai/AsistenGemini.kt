
package id.itera.ac.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.parameter
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String,
    private val urlGemini: String
) : AsistenLaporan {

    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        require(kunci.isNotBlank()) { "Kunci Gemini belum diatur" }

        val jawaban: GeminiResponse = client.post(urlGemini) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(
                GeminiRequest(
                    contents = listOf(
                        Content(parts = listOf(Part(susunPrompt(isi))))
                    ),
                    generationConfig = GenerationConfig(
                        responseMimeType = "application/json",
                        responseSchema = SKEMA_SARAN
                    )
                )
            )
        }.body()

        val teks = jawaban.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")

        Json.decodeFromString<SaranLaporan>(teks)
    }
}
