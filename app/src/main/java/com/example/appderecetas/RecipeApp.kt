package com.example.appderecetas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

// ==========================================
// 1. MODELO DE DATOS
// ==========================================
data class Recipe(
    val id: String,
    val title: String,
    val category: String,
    val ingredients: List<String>,
    val instructions: String
)

// ==========================================
// 2. VIEWMODEL (GESTIÓN DE ESTADO)
// ==========================================
class RecipeViewModel : ViewModel() {
    val recipes = listOf(
        Recipe("1", "Tacos al Pastor", "Mexicana", listOf("Carne de cerdo", "Achiote", "Piña", "Tortillas"), "Marinar la carne, cocinar al sartén, y servir con piña, cebolla y cilantro."),
        Recipe("2", "Pizza Margherita", "Italiana", listOf("Masa de pizza", "Salsa de tomate", "Queso Mozzarella", "Albahaca"), "Extender la masa, colocar la salsa, el queso y hornear a alta temperatura."),
        Recipe("3", "Sushi Roll", "Japonesa", listOf("Arroz para sushi", "Alga Nori", "Salmón", "Aguacate"), "Extender el arroz sobre el alga, añadir el relleno, enrollar con el tapete y cortar."),
        Recipe("4", "Lasaña de Carne", "Italiana", listOf("Placas de pasta", "Carne molida", "Salsa Bechamel", "Queso"), "Intercalar capas de pasta, carne picada y bechamel. Hornear hasta gratinar."),
        Recipe("5", "Paella Valenciana", "Española", listOf("Arroz", "Pollo", "Judías verdes", "Azafrán"), "Sofreír la carne y verduras, añadir el caldo con azafrán y cocinar el arroz a fuego lento.")
    )

    var selectedRecipeId by mutableStateOf<String?>(null)

    fun getSelectedRecipe(): Recipe? {
        return recipes.find { it.id == selectedRecipeId }
    }
}

// ==========================================
// 3. CONTROLADOR DE NAVEGACIÓN
// ==========================================
@Composable
fun RecipeAppNavigation(viewModel: RecipeViewModel = RecipeViewModel()) {
    if (viewModel.selectedRecipeId == null) {
        RecipeListScreen(
            recipes = viewModel.recipes,
            onRecipeClick = { id -> viewModel.selectedRecipeId = id }
        )
    } else {
        RecipeDetailScreen(
            recipe = viewModel.getSelectedRecipe(),
            onBackClick = { viewModel.selectedRecipeId = null }
        )
    }
}

// ==========================================
// 4. PANTALLA: LISTA DE RECETAS
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeListScreen(
    recipes: List<Recipe>,
    onRecipeClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recetario", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recipes) { recipe ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onRecipeClick(recipe.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = recipe.title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = recipe.category,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

// ==========================================
// 5. PANTALLA: DETALLE DE RECETA
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    recipe: Recipe?,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipe?.title ?: "Detalle", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    // 🌟 CAMBIO: Quitamos el icono problemático y pusimos un botón de texto limpio
                    TextButton(onClick = onBackClick) {
                        Text("Volver", color = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
            )
        }
    ) { innerPadding ->
        if (recipe != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Categoría: ${recipe.category}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider()
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Ingredientes:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                recipe.ingredients.forEach { ingredient ->
                    Text(
                        text = "• $ingredient",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Preparación:",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = recipe.instructions,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            Box(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Receta no encontrada", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}