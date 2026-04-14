package com.cclaboratorio01.a2puntosparcial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cclaboratorio01.a2puntosparcial.ui.theme._2PuntosParcialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _2PuntosParcialTheme {

                }
            }
        }
    }


@Composable
@Preview
fun Pantalla2(){

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFA0B5EB),
                        Color(0XFFEA52F8),
                        Color(0xFF0066FF)
                    )
                )
            )
            //poner bordes para que no se pegue contra la pantalla
            .padding(16.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "El Salvador",
                //Color del texto a blanco
                color = Color.White,
                //Aplica negritas a texto
                fontWeight = FontWeight.Bold,
                //Size del texto
                fontSize = 25.sp
            )
            Text(
                "25°C",
                //Color del texto a blanco
                color = Color.White,
                //Aplica negritas a texto
                fontWeight = FontWeight.Bold,
                //Size del texto
                fontSize = 40.sp
            )
            Text(
                "Soleado",
                //Color del texto a blanco
                color = Color.White,
                //Size del texto
                fontSize = 10.sp
            )
         }
            //Espacios
            Spacer(modifier = Modifier.height(32.dp))

            Column(
                modifier = Modifier.fillMaxWidth()

            ) {
                Text(
                    "PRONOSTICO POR HORAS",
                    //Color del texto a blanco
                    color = Color.White,
                    //Size del texto
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(modifier = Modifier.fillMaxWidth(),
                    //separa de izquierda a derecha en automatico y acomoda elementos en medio de estos extremos
                    Arrangement.SpaceBetween
                    ){
                    PronosticoHoras("Ahora","☀️","25°")

                    PronosticoHoras("14:00","☀️","26°")

                    PronosticoHoras("16:00","⛅","24°")

                    PronosticoHoras("18:00","⛅","22°")

                    PronosticoHoras("20:00","🌙","20°")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            ),
            //redondear Esquinas
            shape = RoundedCornerShape(16.dp)
        )
        {
            Column (
                modifier = Modifier.fillMaxWidth()
                    .padding(18.dp)
            ) {

                Text(
                    "DETALLES",
                    //Color del texto a blanco
                    color = Color.White,
                    //Size del texto
                    fontSize = 15.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Humedad",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 10.sp
                        )

                        Text(
                            "65%",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Viento",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 10.sp
                        )

                        Text(
                            "12km/h",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Presion",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 10.sp
                        )

                        Text(
                            "1012 hPa",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "JV",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 10.sp
                        )

                        Text(
                            "5",
                            //Color del texto a blanco
                            color = Color.White,
                            //Size del texto
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

        }

        Spacer(modifier = Modifier.height(20.dp))
        
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "PRONOSTICO SEMANAL",
                //Color del texto a blanco
                color = Color.White,
                //Size del texto
                fontSize = 15.sp
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f)
            ),
            //redondear Esquinas
            shape = RoundedCornerShape(16.dp)
        )
        {
            Column (
                modifier = Modifier.fillMaxWidth()
                    .padding(8.dp),
                Arrangement.SpaceBetween
            ) {
            }

            PronosticoSemanal("Lun","☀️","28°","22°")

            PronosticoSemanal("Mar","⛅","27°","21°")

            PronosticoSemanal("Mie","🌧️","26°","20°")

            PronosticoSemanal("Jue","⛅","25°","19°")

            PronosticoSemanal("Vie","🌦️","24°","18°")
            }


    }
}

@Composable
fun PronosticoHoras(Hora: String, Clima: String, Temperatura: String){

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            Hora,
            //Color del texto a blanco
            color = Color.White,
            //Size del texto
            fontSize = 15.sp
        )

        Text(
            Clima,
            //Color del texto a blanco
            color = Color.White,
            //Size del texto
            fontSize = 15.sp
        )

        Text(
            Temperatura,
            //Color del texto a blanco
            color = Color.White,
            //Size del texto
            fontSize = 15.sp
        )

    }
}

@Composable
fun PronosticoSemanal (Dia: String, Clima: String,TemperaturaAlta: String,TemperaturaBaja: String){

    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(15.dp),
        Arrangement.SpaceBetween
    ) {
        Text(
            Dia,
            //Color del texto a blanco
            color = Color.White,
            //Size del texto
            fontSize = 15.sp
        )

        Text(
            Clima,
            //Color del texto a blanco
            color = Color.White,
            //Size del texto
            fontSize = 15.sp
        )

        Row() {
            Text(
                TemperaturaAlta,
                //Color del texto a blanco
                color = Color.White,
                //Size del texto
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "/",
                //Color del texto a blanco
                color = Color.White.copy(alpha = 0.6f),
                //Size del texto
                fontSize = 15.sp,

            )

            Text(
                TemperaturaBaja,
                //Color del texto a blanco
                color = Color.White.copy(alpha = 0.6f),
                //Size del texto
                fontSize = 15.sp
            )
        }
    }

}

@Composable
fun GreetingPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush. verticalGradient(
                    colors = listOf( Color(0xFF72EAFF),
                        Color(0xFF72C2FF),
                        Color(0xFF003888)
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "San Miguel",
            fontWeight = FontWeight.Bold,
            color = Color.White,
            fontSize = 35.sp,

            )


        Text(
            "46°C",
            fontSize = 65.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White

        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "🧭",
            fontSize = 85.sp,
        )

        Spacer(modifier = Modifier.height(15.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.2f),
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(15.dp)

        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "HUM",
                        color = Color.White.copy(alpha = 0.4f)

                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        "65%",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White

                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        "VIENTO",
                        color = Color.White.copy(alpha = 0.4f)

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "12 km/h",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White

                    )
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally

                ) {
                    Text(
                        "LLUVIA",
                        color = Color.White.copy(alpha = 0.4f)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "10%",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color.White

                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(color = Color.White),
            contentAlignment = Alignment.Center
        ){
            Text(
                "ACTUALIZAR",
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                modifier = Modifier.padding(15.dp)


            )
        }


    }
}


