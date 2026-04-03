

package com.example.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatalogoComponentesScreen()
                }
            }
        }
    }
}

@Composable
fun CatalogoComponentesScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Exploración de componentes",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item { CategoryTitle("Contenedores") }
        item { LazyColumnDemo() }
        item { LazyRowDemo() }
        item { GridDemo() }
        item { ConstraintLayoutDemo() }
        item { ScaffoldDemo() }
        item { SurfaceDemo() }
        item { ChipDemo() }
        item { BackdropScaffoldDemo() }
        item { FlowRowDemo() }
        item { FlowColumnDemo() }

        item { CategoryTitle("Controles 1") }
        item { AlertDialogDemo() }
        item { CardDemo() }
        item { CheckboxDemo() }
        item { FloatingActionButtonDemo() }
        item { IconDemo() }
        item { ImageDemo() }
        item { ProgressBarDemo() }
        item { RadioButtonDemo() }
        item { SliderDemo() }
        item { SpacerDemo() }
        item { SwitchDemo() }
        item { TopAppBarDemo() }

        item { CategoryTitle("Controles 2") }
        item { BottomNavigationDemo() }
        item { DialogDemo() }
        item { DividerDemo() }
        item { DropdownMenuDemo() }
        item { LazyVerticalGridDemo() }
        item { NavigationRailDemo() }
        item { OutlinedTextFieldDemo() }
        item { PagerDemo() }
        item { SnackbarDemo() }
        item { TabRowDemo() }
        item { TooltipDemo() }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
@Composable
fun CategoryTitle(title: String) {
    Text(
        text = title,
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun DemoCard(title: String, content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
            content()
        }
    }
}

@Composable
fun SmallBox(label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(text = label)
    }
}

@Composable
fun LazyColumnDemo() {
    DemoCard("LazyColumn") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Item 1", "Item 2", "Item 3", "Item 4", "Item 5")) { item ->
                    SmallBox(
                        label = item,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun LazyRowDemo() {
    DemoCard("LazyRow") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("A", "B", "C", "D", "E")) { item ->
                    SmallBox(
                        label = item,
                        modifier = Modifier
                            .width(80.dp)
                            .fillMaxHeight()
                    )
                }
            }
        }
    }
}

@Composable
fun GridDemo() {
    DemoCard("Grid") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SmallBox("1", Modifier.width(70.dp))
                SmallBox("2", Modifier.width(70.dp))
                SmallBox("3", Modifier.width(70.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SmallBox("4", Modifier.width(70.dp))
                SmallBox("5", Modifier.width(70.dp))
                SmallBox("6", Modifier.width(70.dp))
            }
        }
    }
}

@Composable
fun ConstraintLayoutDemo() {
    DemoCard("ConstraintLayout") {
        Text("Versión segura del catálogo: este demo queda como placeholder.")
        Text("Si luego quieres el real, se agrega la dependencia y te lo paso.")
    }
}

@Composable
fun ScaffoldDemo() {
    var selected by remember { mutableIntStateOf(0) }

    DemoCard("Scaffold") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
        ) {
            Scaffold(
                topBar = {
                    Surface(shadowElevation = 4.dp) {
                        Text(
                            text = "Barra superior de Scaffold",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        )
                    }
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = { }) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar")
                    }
                },
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(
                            selected = selected == 0,
                            onClick = { selected = 0 },
                            icon = { Icon(Icons.Default.Home, contentDescription = null) },
                            label = { Text("Inicio") }
                        )
                        NavigationBarItem(
                            selected = selected == 1,
                            onClick = { selected = 1 },
                            icon = { Icon(Icons.Default.Person, contentDescription = null) },
                            label = { Text("Perfil") }
                        )
                    }
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Contenido")
                }
            }
        }
    }
}

@Composable
fun SurfaceDemo() {
    DemoCard("Surface") {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            tonalElevation = 5.dp,
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Text(
                text = "Este bloque está dentro de un Surface",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun ChipDemo() {
    DemoCard("Chip") {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text("Chip 1", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            }
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Text("Chip 2", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            }
        }
    }
}

@Composable
fun BackdropScaffoldDemo() {
    DemoCard("BackdropScaffold") {
        Text(
            text = "Ejemplo visual de BackdropScaffold",
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE3F2FD))
                    .padding(12.dp)
            ) {
                Text(
                    text = "Capa trasera",
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text("Aquí irían filtros o acciones.")
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .align(Alignment.BottomCenter),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                tonalElevation = 6.dp,
                shadowElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Capa frontal",
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Este bloque simula el frente del BackdropScaffold.")
                }
            }
        }
    }
}
@Composable
fun FlowRowDemo() {
    DemoCard("FlowRow") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text("Android", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text("Compose", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text("Kotlin", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text("UI", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text("Fila", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text("Wrap", modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                }
            }
        }
    }
}

@Composable
fun FlowColumnDemo() {
    DemoCard("FlowColumn") {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SmallBox("A", Modifier.width(60.dp))
                SmallBox("B", Modifier.width(60.dp))
                SmallBox("C", Modifier.width(60.dp))
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SmallBox("D", Modifier.width(60.dp))
                SmallBox("E", Modifier.width(60.dp))
                SmallBox("F", Modifier.width(60.dp))
            }
        }
    }
}

@Composable
fun AlertDialogDemo() {
    var open by remember { mutableStateOf(false) }

    DemoCard("AlertDialog") {
        Button(onClick = { open = true }) {
            Text("Mostrar AlertDialog")
        }

        if (open) {
            AlertDialog(
                onDismissRequest = { open = false },
                title = { Text("Confirmación") },
                text = { Text("Este es un AlertDialog de ejemplo.") },
                confirmButton = {
                    TextButton(onClick = { open = false }) {
                        Text("Aceptar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { open = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun CardDemo() {
    DemoCard("Card") {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Título", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Contenido dentro de una Card.")
            }
        }
    }
}

@Composable
fun CheckboxDemo() {
    var checked by remember { mutableStateOf(false) }

    DemoCard("Checkbox") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (checked) "Marcado" else "No marcado")
        }
    }
}

@Composable
fun FloatingActionButtonDemo() {
    DemoCard("FloatingActionButton") {
        FloatingActionButton(onClick = { }) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }
    }
}

@Composable
fun IconDemo() {
    DemoCard("Icon") {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(Icons.Default.Home, contentDescription = "Inicio", modifier = Modifier.size(32.dp))
            Icon(Icons.Default.Favorite, contentDescription = "Favorito", modifier = Modifier.size(32.dp))
            Icon(Icons.Default.Person, contentDescription = "Perfil", modifier = Modifier.size(32.dp))
        }
    }
}

@Composable
fun ImageDemo() {
    DemoCard("Image") {
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen ejemplo",
            modifier = Modifier.size(90.dp)
        )
    }
}

@Composable
fun ProgressBarDemo() {
    DemoCard("ProgressBar") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            CircularProgressIndicator()
        }
    }
}

@Composable
fun RadioButtonDemo() {
    var selected by remember { mutableStateOf("Opción 1") }
    val options = listOf("Opción 1", "Opción 2", "Opción 3")

    DemoCard("RadioButton") {
        Column(modifier = Modifier.selectableGroup()) {
            options.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selected == option,
                        onClick = { selected = option }
                    )
                    Text(option)
                }
            }
        }
    }
}

@Composable
fun SliderDemo() {
    var value by remember { mutableFloatStateOf(0.4f) }

    DemoCard("Slider") {
        Column {
            Slider(
                value = value,
                onValueChange = { value = it }
            )
            Text("Valor: ${(value * 100).toInt()}%")
        }
    }
}

@Composable
fun SpacerDemo() {
    DemoCard("Spacer") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SmallBox("A")
            Spacer(modifier = Modifier.width(20.dp))
            SmallBox("B")
            Spacer(modifier = Modifier.width(20.dp))
            SmallBox("C")
        }
    }
}

@Composable
fun SwitchDemo() {
    var checked by remember { mutableStateOf(false) }

    DemoCard("Switch") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (checked) "Activado" else "Desactivado")
        }
    }
}

@Composable
fun TopAppBarDemo() {
    DemoCard("TopAppBar") {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 4.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Menu, contentDescription = "Menú")
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Barra superior",
                        fontWeight = FontWeight.Medium
                    )
                }

                Icon(Icons.Default.Search, contentDescription = "Buscar")
            }
        }
    }
}

@Composable
fun BottomNavigationDemo() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Inicio", "Buscar", "Perfil")
    val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.Person)

    DemoCard("BottomNavigation") {
        NavigationBar {
            items.forEachIndexed { index, label ->
                NavigationBarItem(
                    selected = selected == index,
                    onClick = { selected = index },
                    icon = { Icon(icons[index], contentDescription = label) },
                    label = { Text(label) }
                )
            }
        }
    }
}

@Composable
fun DialogDemo() {
    var open by remember { mutableStateOf(false) }

    DemoCard("Dialog") {
        Button(onClick = { open = true }) {
            Text("Mostrar Dialog")
        }

        if (open) {
            Dialog(onDismissRequest = { open = false }) {
                Surface(shape = RoundedCornerShape(16.dp), tonalElevation = 4.dp) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Este es un Dialog simple")
                        Button(onClick = { open = false }) {
                            Text("Cerrar")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DividerDemo() {
    DemoCard("Divider") {
        Text("Texto arriba")
        HorizontalDivider()
        Text("Texto abajo")
    }
}

@Composable
fun DropdownMenuDemo() {
    var expanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf("Selecciona una opción") }

    DemoCard("DropdownMenu") {
        Box {
            Button(onClick = { expanded = true }) {
                Text(selectedText)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf("Opción 1", "Opción 2", "Opción 3").forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            selectedText = option
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun LazyVerticalGridDemo() {
    DemoCard("LazyVerticalGrid") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                userScrollEnabled = false
            ) {
                items(listOf("1", "2", "3", "4", "5", "6")) { item ->
                    SmallBox(
                        label = item,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun NavigationRailDemo() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Inicio", "Buscar", "Perfil")
    val icons = listOf(Icons.Default.Home, Icons.Default.Search, Icons.Default.Person)

    DemoCard("NavigationRail") {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
        ) {
            NavigationRail {
                items.forEachIndexed { index, label ->
                    NavigationRailItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(icons[index], contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(start = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Sección: ${items[selected]}")
            }
        }
    }
}

@Composable
fun OutlinedTextFieldDemo() {
    var text by remember { mutableStateOf("") }

    DemoCard("OutlinedTextField") {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Escribe aquí") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun PagerDemo() {
    val pagerState = rememberPagerState(pageCount = { 3 })

    DemoCard("Pager") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
        ) {
            HorizontalPager(state = pagerState) { page ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                        .background(
                            when (page) {
                                0 -> MaterialTheme.colorScheme.primaryContainer
                                1 -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.tertiaryContainer
                            },
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Página ${page + 1}", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SnackbarDemo() {
    DemoCard("Snackbar") {
        Snackbar(
            modifier = Modifier.fillMaxWidth(),
            action = {
                TextButton(onClick = { }) {
                    Text("OK")
                }
            }
        ) {
            Text("Este es un Snackbar")
        }
    }
}

@Composable
fun TabRowDemo() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Uno", "Dos", "Tres")

    DemoCard("TabRow") {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        Text("Pestaña actual: ${tabs[selectedTab]}")
    }
}

@Composable
fun TooltipDemo() {
    DemoCard("Tooltip") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Info, contentDescription = "Info")
            }
            Text("Tooltip: demo seguro tipo placeholder")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewCatalogoComponentesScreen() {
    MaterialTheme {
        CatalogoComponentesScreen()
    }
}