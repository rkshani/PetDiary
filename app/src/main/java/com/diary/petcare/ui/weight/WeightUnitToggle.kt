package com.diary.petcare.ui.weight

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.diary.petcare.domain.model.WeightUnit

/** Small kg / lb switch so the user can change the weight unit right on the weight screens. */
@Composable
fun WeightUnitToggle(
    selected: WeightUnit,
    onSelect: (WeightUnit) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WeightUnit.entries.forEach { u ->
            FilterChip(
                selected = selected == u,
                onClick = { if (selected != u) onSelect(u) },
                label = { Text(u.short) },
            )
        }
    }
}

/** Short unit symbol shown on chips and field suffixes. */
val WeightUnit.short: String
    get() = when (this) {
        WeightUnit.KG -> "kg"
        WeightUnit.LB -> "lb"
    }
