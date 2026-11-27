package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BusinessCardTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD9EAD3)
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardPreview() {

    BusinessCardTheme {
        BusinessCard()
    }
}

@Composable
fun BusinessCard() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Logo()

        Text(
            text = "Jennifer Doe",
            fontSize = 36.sp,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = "Android Developer Extraordinaire",
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
        Info()
    }
}



@Composable
fun Logo() {

    Image(
        painter = painterResource(R.drawable.android_logo),
        contentDescription = "Android Logo",
        modifier = Modifier.size(100.dp)
    )
}


@Composable
fun Info() {

    Column(
        modifier = Modifier.padding(top = 40.dp)
    ) {

        // SỐ ĐIỆN THOẠI
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "☎",
                fontSize = 20.sp
            )

            Text(
                text = "+843",
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }


        // TÀI KHOẢN
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 16.dp)
        ) {

            Text(
                text = "↗",
                fontSize = 20.sp
            )

            Text(
                text = "@laptrinhdidong",
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }


        // EMAIL
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 16.dp)
        ) {

            Text(
                text = "✉",
                fontSize = 20.sp
            )

            Text(
                text = "thanhlt.24ceb@vku.udn.vn",
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }
    }
}



