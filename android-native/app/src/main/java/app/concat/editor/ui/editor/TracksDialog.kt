// SPDX-License-Identifier: AGPL-3.0-or-later
// SPDX-FileCopyrightText: 2026 Jareer Abdullah

package app.concat.editor.ui.editor

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.concat.editor.R
import app.concat.editor.api.ProjectView
import app.concat.editor.ui.icons.ConcatIcons
import app.concat.editor.ui.theme.ConcatColors

/** Lists every lane (empty ones included) and deletes one after confirmation. */
@Composable
fun TracksDialog(
    view: ProjectView,
    onDismiss: () -> Unit,
    onDelete: (String) -> Unit,
) {
    var pendingId by remember { mutableStateOf<String?>(null) }
    val tracks = view.tracks.asReversed()
    val canDelete = view.tracks.size > 1

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.configPane_tracks)) },
        text = {
            LazyColumn(modifier = Modifier.heightIn(max = 360.dp)) {
                itemsIndexed(tracks, key = { _, track -> track.id }) { index, track ->
                    val count = view.clips.count { it.trackId == track.id }
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                stringResource(R.string.studio_track, index + 1),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Medium,
                                color = ConcatColors.fg,
                            )
                            Text(
                                if (count == 0) stringResource(R.string.phoneTracks_empty)
                                else stringResource(R.string.phoneTracks_clips, count),
                                fontSize = 12.sp,
                                color = ConcatColors.fgDim,
                            )
                        }
                        IconButton(
                            onClick = { pendingId = track.id },
                            enabled = canDelete,
                        ) {
                            Icon(
                                ConcatIcons.Trash,
                                contentDescription = stringResource(R.string.common_delete),
                                tint = if (canDelete) ConcatColors.danger else ConcatColors.fgDim.copy(alpha = 0.4f),
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.phoneCommon_ok)) }
        },
    )

    val pending = pendingId?.let { id -> view.tracks.firstOrNull { it.id == id } }
    if (pending != null) {
        val count = view.clips.count { it.trackId == pending.id }
        val message = when {
            count == 0 -> stringResource(R.string.timeline_deleteTrackEmpty)
            count == 1 -> stringResource(R.string.timeline_deleteTrackOneClip)
            else -> stringResource(R.string.timeline_deleteTrackClips, count)
        }
        AlertDialog(
            onDismissRequest = { pendingId = null },
            title = { Text(stringResource(R.string.timeline_deleteTrackTitle)) },
            text = { Text(message) },
            confirmButton = {
                TextButton(onClick = {
                    onDelete(pending.id)
                    pendingId = null
                }) { Text(stringResource(R.string.common_delete), color = ConcatColors.danger) }
            },
            dismissButton = {
                TextButton(onClick = { pendingId = null }) { Text(stringResource(R.string.common_cancel)) }
            },
        )
    }
}
