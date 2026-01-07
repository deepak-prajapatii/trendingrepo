package com.trendinggithubrepo.repositorylist

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.trendinggithubrepo.utils.LanguageMapper
import com.trenrepo.domain.entity.RepoDetails


@Composable
fun RepositoryScreen(
    viewModel: RepositoryViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = { },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            BasicTextField(
                value = "",
                onValueChange = { /*TODO*/ },

                )
        }
        Spacer(modifier = Modifier.height(32.dp))
        state.repos.forEach { repo ->
            RepositoryCard(repo)
        }
    }
}


@Composable
fun RepositoryCard(repoDetails: RepoDetails) {
    Card(modifier = Modifier.padding(16.dp)) {
        Column {
            Row(modifier = Modifier.fillMaxWidth()) {
                AsyncImage(
                    model = repoDetails.owner.avatarUrl, contentDescription = "Avatar",
                    modifier = Modifier.size(48.dp)
                )
                Column(modifier = Modifier.padding(8.dp)) {
                    Text(text = repoDetails.fullName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = repoDetails.description ?: "No description",
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "⭐ ${repoDetails.stargazersCount}",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(8.dp)
                )

                Row {

                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(
                                color = LanguageMapper.languageColor(repoDetails.name),
                                shape = CircleShape
                            )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = " ${repoDetails.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}