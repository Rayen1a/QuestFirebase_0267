package com.example.questfirebase_0267.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.questfirebase_0267.modeldata.DetailSiswa
import com.example.questfirebase_0267.modeldata.UIStateSiswa
import com.example.questfirebase_0267.modeldata.toDataSiswa
import com.example.questfirebase_0267.modeldata.toUiStateSiswa
import com.example.questfirebase_0267.repositori.RepositorySiswa
import com.example.questfirebase_0267.view.route.DestinasiEdit
import kotlinx.coroutines.launch

