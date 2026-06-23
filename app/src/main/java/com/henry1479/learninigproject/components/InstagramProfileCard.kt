package com.henry1479.learninigproject.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.henry1479.learninigproject.R
import com.henry1479.learninigproject.domain.InstagramModel


@Composable
fun InstagramProfileCard(
    model: InstagramModel,
    onFollowButtonClickListener: (model: InstagramModel) -> Unit
) {

    Card(
        modifier = Modifier.background(MaterialTheme.colorScheme.background),
        shape = RoundedCornerShape(
            topStart = 4.dp,
            topEnd = 4.dp
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
    ) {
        Header()
        Text(
            modifier = Modifier.padding(30.dp, 0.dp),
            fontSize = 20.sp,
            fontStyle = FontStyle.Italic,
            text = "Instagram ${model.id}"
        )
        Text(
            modifier = Modifier.padding(30.dp, 0.dp),
            fontStyle = FontStyle.Italic,
            text = "${model.title} #Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed justo elit, gravida eget"
        )
        Spacer(Modifier.height(20.dp))
        CustomButton(model.isFollow) { onFollowButtonClickListener(model) }

    }
}


@Composable
private fun CustomButton(isFollow: Boolean, clickListener: () -> Unit) {
    Button(
        // изменение цвета кнопки в зависимости от состояния
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isFollow) {
                MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.2f)
            } else {
                MaterialTheme.colorScheme.onSecondary
            }
        ),
        onClick = { clickListener() },
        modifier = Modifier.padding(20.dp, 5.dp)
    ) {
        val text = if (isFollow) {
            "Follow"
        } else {
            "Unfollow"
        }
        Text(text = text)
    }


}


@Composable
private fun Header() {
    Row(
        modifier = Modifier
            .fillMaxWidth(),

        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.padding(0.dp, 20.dp)
        ) {
            Image(
                modifier = Modifier
                    .size(50.dp)
                    .clip(CircleShape),
                painter = painterResource(R.drawable.instagram),
                contentDescription = "",
                contentScale = ContentScale.FillHeight
            )
        }

        UserStatistics(name = "Posts", value = "6.950")
        UserStatistics(name = "Followers", value = "436M")
        UserStatistics(name = "Following", value = "76")

    }
}

@Composable
private fun UserStatistics(
    name: String,
    value: String
) {
    Column(
        modifier = Modifier.height(80.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        Text(
            fontSize = 24.sp,
            fontStyle = FontStyle.Italic,
            text = value
        )

        Text(
            fontSize = 15.sp,
            text = name
        )
    }

}




