package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonadeApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {
    // Déclaration des variables
    var currentStep by remember { mutableStateOf(LemonadeStep.SELECT_LEMON) }
    var squeezeCount by remember { mutableIntStateOf(0) }
    var requiredSqueezes by remember { mutableIntStateOf(0) }

    // Fonction pour gérer les clics aléatoires
    val onLemonClick: () -> Unit = {
        when (currentStep) {
            LemonadeStep.SELECT_LEMON -> {
                currentStep = LemonadeStep.SQUEEZE_LEMON
                squeezeCount = 0
                requiredSqueezes = Random.nextInt(2, 5) // 2, 3 ou 4
            }
            LemonadeStep.SQUEEZE_LEMON -> {
                squeezeCount++
                if (squeezeCount >= requiredSqueezes) {
                    currentStep = LemonadeStep.DRINK_LEMONADE
                }
            }
            LemonadeStep.DRINK_LEMONADE -> {
                currentStep = LemonadeStep.RESTART
            }
            LemonadeStep.RESTART -> {
                currentStep = LemonadeStep.SELECT_LEMON
            }
        }
    }
// Barre de titre jaune
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFEB3B)) // Jaune
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Lemonade",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Image interactive (en haut)
        LemonadeImage(
            currentStep = currentStep,
            onLemonClick = onLemonClick,
            modifier = Modifier.size(250.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Texte d'instruction (en dessous de l'image)
        LemonadeInstruction(
            currentStep = currentStep,
            squeezeCount = squeezeCount,
            requiredSqueezes = requiredSqueezes,
            modifier = Modifier
        )
    }
}

@Composable
fun LemonadeInstruction(
    currentStep: LemonadeStep,
    squeezeCount: Int,
    requiredSqueezes: Int,
    modifier: Modifier = Modifier
) {
    val instructionText = when (currentStep) {
        LemonadeStep.SELECT_LEMON -> stringResource(R.string.tap_tree)
        LemonadeStep.SQUEEZE_LEMON -> {
            val remaining = requiredSqueezes - squeezeCount
            stringResource(R.string.keep_tapping_with_count, remaining)
        }
        LemonadeStep.DRINK_LEMONADE -> stringResource(R.string.tap_drink)
        LemonadeStep.RESTART -> stringResource(R.string.tap_restart)
    }

    Text(
        text = instructionText,
        modifier = modifier,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        color = MaterialTheme.colorScheme.onBackground
    )
}

@Composable
fun LemonadeImage(
    currentStep: LemonadeStep,
    onLemonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val (imageRes, contentDescription) = when (currentStep) {
        LemonadeStep.SELECT_LEMON -> Pair(
            R.drawable.lemon_tree,
            stringResource(R.string.lemon_tree)
        )
        LemonadeStep.SQUEEZE_LEMON -> Pair(
            R.drawable.lemon_squeeze,
            stringResource(R.string.lemon)
        )
        LemonadeStep.DRINK_LEMONADE -> Pair(
            R.drawable.lemon_drink,
            stringResource(R.string.glass_lemonade)
        )
        LemonadeStep.RESTART -> Pair(
            R.drawable.lemon_restart,
            stringResource(R.string.empty_glass)
        )
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFFE8F5E8))
            .border(
                width = 2.dp,
                color = Color(0xFF4CAF50),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(onClick = onLemonClick) // CORRECTION : Syntaxe correcte pour clickable
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        )
    }
}

// Enumération pour les états de l'application
enum class LemonadeStep {
    SELECT_LEMON,      // Étape 1: Sélectionner un citron
    SQUEEZE_LEMON,     // Étape 2: Presser le citron
    DRINK_LEMONADE,    // Étape 3: Boire la citronnade
    RESTART            // Étape 4: Redémarrer
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    MyApplicationTheme {
        LemonadeApp()
    }
}