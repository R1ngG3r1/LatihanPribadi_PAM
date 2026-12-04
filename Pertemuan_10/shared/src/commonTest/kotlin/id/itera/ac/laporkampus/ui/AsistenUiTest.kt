
package id.itera.ac.laporkampus.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class AsistenUiTest {

    @Test
    fun judulAsistenDitampilkan() = runComposeUiTest {
        setContent {
            LayarAsisten(
                vm = AsistenViewModel(AsistenBerhasil())
            )
        }

        onNodeWithText("Asisten laporan")
            .assertIsDisplayed()
    }

    @Test
    fun tombolMintaSaranNonaktifSaatKosong() = runComposeUiTest {
        setContent {
            LayarAsisten(
                vm = AsistenViewModel(AsistenBerhasil())
            )
        }

        onNodeWithText("Minta saran")
            .assertIsNotEnabled()
    }

    @Test
    fun tombolMintaSaranAktifSetelahMengisiDeskripsi() = runComposeUiTest {
        setContent {
            LayarAsisten(
                vm = AsistenViewModel(AsistenBerhasil())
            )
        }

        onNodeWithText("Deskripsi kerusakan")
            .performTextInput("AC GKU 1 rusak")

        onNodeWithText("Minta saran")
            .assertIsEnabled()
    }
}
