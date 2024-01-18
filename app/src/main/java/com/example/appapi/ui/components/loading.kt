import android.annotation.SuppressLint
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appapi.CocktailsViewModel
import com.example.appapi.accentColor
import kotlinx.coroutines.delay

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun LoadingIndicator(viewModel: CocktailsViewModel) {
    val currentProgress by viewModel.progressLoading.collectAsState()
    val scope = rememberCoroutineScope() // Create a coroutine scope

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.End,
        modifier = Modifier.fillMaxWidth()
    ) {
        CircularProgressIndicator(
            progress = currentProgress,
            color = accentColor,
            modifier = Modifier.fillMaxHeight(0.5f).aspectRatio(1f)
        )
    }
}

@Preview (heightDp = 75)
@Composable
fun PreviewLoading() {
    val vm = CocktailsViewModel()
    var loadingProgress by remember { mutableStateOf(0) }

    LaunchedEffect(vm) {
        for (i in 1..100 step 10) {
            loadingProgress = i
            vm.updateProgressLoading(i)
            delay(1000)
        }
    }

    LoadingIndicator(vm)
}
