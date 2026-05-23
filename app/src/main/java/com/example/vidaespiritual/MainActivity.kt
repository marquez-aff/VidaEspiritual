package com.example.vidaespiritual

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vidaespiritual.ui.theme.VidaEspiritualTheme
import kotlin.random.Random

// Estructura de la oración
data class Oracion(val titulo: String, val contenido: String)

// --- DEFINICIÓN DE TUS COLORES ---
val BlancoPuro = Color(0xFFFFFFFF)
val AzulCieloSuave = Color(0xFFE3F2FD)
val AzulCieloFuerte = Color(0xFF90CAF9)
val AmariloOro = Color(0xFFFFD700) // Color para nuestro nuevo logo de sol
val GrisTexto = Color(0xFF546E7A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VidaEspiritualTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent
                ) { innerPadding ->
                    PantallaRacha(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PantallaRacha(modifier: Modifier = Modifier) {
    val contexto = LocalContext.current
    val cajaFuerte = remember {
        contexto.getSharedPreferences("MisDatosGuardados", Context.MODE_PRIVATE)
    }

    var racha by remember {
        mutableStateOf(cajaFuerte.getInt("racha_oracion", 0))
    }

    val listaOraciones = remember {
        listOf(
            Oracion("Padre Nuestro", "Padre nuestro que estás en el cielo, santificado sea tu Nombre; venga a nosotros tu Reino; hágase tu voluntad en la tierra como en el cielo. Danos hoy nuestro pan de cada día; perdona nuestras ofensas, como también nosotros perdonamos a los que nos ofenden; no nos dejes caer en la tentación, y líbranos del mal. Amén."),
            Oracion("Ave María", "Dios te salve, María, llena eres de gracia; el Señor es contigo. Bendita tú eres entre todas las mujeres, y bendito es el fruto de tu vientre, Jesús. Santa María, Madre de Dios, ruega por nosotros, pecadores, ahora y en la hora de nuestra muerte. Amén."),
            Oracion("Gloria", "Gloria al Padre, y al Hijo, y al Espíritu Santo. Como era en el principio, ahora y siempre, por los siglos de los siglos. Amén."),
            Oracion("Credo de los Apóstoles", "Creo en Dios, Padre Todopoderoso, Creador del cielo y de la tierra. Creo en Jesucristo, su único Hijo, nuestro Señor, que fue concebido por obra y gracia del Espíritu Santo, nació de Santa María Virgen, padeció bajo el poder de Poncio Pilato, fue crucified, muerto y sepultado, descendió a los infiernos, al tercer día resucitó de entre los muertos, subió a los cielos y está sentado a la derecha de Dios, Padre todopoderoso. Desde allí ha de venir a juzgar a vivos y muertos. Creo en el Espíritu Santo, la santa Iglesia Católica, la comunión de los santos, el perdón de los pecados, la resurrección de la carne y la vida eterna. Amén."),
            Oracion("La Salve", "Dios te salve, Reina y Madre de misericordia, vida, dulzura y esperanza nuestra; Dios te salve. A ti llamamos los desterrados hijos de Eva; a ti suspiramos, gimiendo y llorando, en este valle de lágrimas. Ea, pues, Señora, abogada nuestra, vuelve a nosotros esos tus ojos misericordiosos; y después de este destierro muéstranos a Jesús, fruto bendito de tu vientre. ¡Oh clementísima, oh piadosa, oh dulce Virgen María! Ruega por nosotros, Santa Madre de Dios, para que seamos dignos de alcanzar las promesas de Nuestro Señor Jesucristo. Amén."),
            Oracion("Ángel de mi Guarda", "Ángel de mi guarda, dulce compañía, no me desampares, ni de noche ni de día, no me dejes solo, que me perdería, hasta que me pongas, en paz y alegría, con todos los santos, Jesús, José y María. Amén."),
            Oracion("Oración a San Miguel Arcángel", "San Miguel Arcángel, defiéndenos en la lucha. Sé nuestro amparo contra la perversidad y acechanzas del demonio. Que Dios manifieste su poder sobre él, es nuestra humilde súplica. Y tú, oh Príncipe de la Milicia Celestial, con el poder que Dios te ha conferido, arroja al infierno a Satanás y a los demás espíritus malignos que vagan por el mundo para la perdición de las almas. Amén."),
            Oracion("Acto de Contrición", "Señor mío Jesucristo, Dios y Hombre verdadero, Creador, Padre y Redentor mío; por ser vos quien sois, bondad infinita, y porque os amo sobre todas las cosas, me pesa de todo corazón de haberos ofendido; también me pesa porque podéis castigarme con las penas del infierno. Ayudado de vuestra divina gracia, propongo firmemente nunca más pecar, confesarme y cumplir la penitencia que me fuere impuesta. Amén."),
            Oracion("Oración de San Francisco por la Paz", "Señor, hazme un instrumento de tu paz. Donde haya odio, siembre yo amor; donde haya injuria, perdón; donde haya duda, fe; donde haya desesperación, esperanza; donde haya tinieblas, luz; donde haya tristeza, alegría. Oh Divino Maestro, concédeme que no busque ser consolado sino consolar; ser comprendido sino comprender; ser amado sino amar. Porque dando es como recibimos, olvidando es como nos encontramos, y perdonando es como somos perdonados. Amén.")
        )
    }

    var indiceOracionActual by remember {
        mutableStateOf(cajaFuerte.getInt("indice_oracion", Random.nextInt(listaOraciones.size)))
    }

    LaunchedEffect(indiceOracionActual) {
        cajaFuerte.edit().putInt("indice_oracion", indiceOracionActual).apply()
    }

    val oracionDelDia = listaOraciones[indiceOracionActual]

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = listOf(BlancoPuro, AzulCieloSuave)))
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // --- NUEVA CABECERA CON LOGO VECTORIAL CREATIVO ---
            Row(
                modifier = Modifier.padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Aquí cargamos la imagen del sol que acabas de guardar
                Icon(
                    painter = painterResource(id = R.drawable.ic_sol_espiritual),
                    contentDescription = "Logo Sol Espiritual",
                    tint = AmariloOro, // Lo pintamos con tu color amarillo creativo
                    modifier = Modifier.size(36.dp) // Le damos un tamaño más grande e imponente
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Vida Espiritual",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = AzulCieloFuerte
                )
            }

            // Tarjeta de Racha Blanca
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoPuro),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start
                ) {
                    Text(text = "🔥", fontSize = 45.sp)
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text(
                            text = "$racha Días",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            color = GrisTexto
                        )
                        Text(
                            text = "Tu racha de oración",
                            fontSize = 15.sp,
                            color = Color.Gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Etiqueta de la Lección
            Text(
                text = "📖 Tu oración de hoy",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = GrisTexto,
                modifier = Modifier.align(Alignment.Start).padding(bottom = 10.dp)
            )

            // Tarjeta de la Oración Blanca
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoPuro),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = oracionDelDia.titulo,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = AzulCieloFuerte,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = oracionDelDia.contenido,
                        fontSize = 17.sp,
                        color = GrisTexto,
                        lineHeight = 28.sp,
                        textAlign = TextAlign.Justify
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botón Azul Cielo
            Button(
                onClick = {
                    racha++
                    cajaFuerte.edit().putInt("racha_oracion", racha).apply()

                    var nuevoIndice = Random.nextInt(listaOraciones.size)
                    while (nuevoIndice == indiceOracionActual) {
                        nuevoIndice = Random.nextInt(listaOraciones.size)
                    }
                    indiceOracionActual = nuevoIndice
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AzulCieloFuerte,
                    contentColor = BlancoPuro
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp)
            ) {
                Text(
                    text = "¡He rezado con devoción! 🙏",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}