package com.rmblack.selfyar.repository

import com.rmblack.selfyar.network.api.BaseApiResponse
import com.rmblack.selfyar.network.datasource.RemoteDataSource
import com.rmblack.selfyar.network.models.ApiCallResult
import com.rmblack.selfyar.network.models.request.LoginRequest
import com.rmblack.selfyar.network.models.response.LoginResponse
import com.rmblack.selfyar.network.models.response.Self
import dagger.hilt.android.scopes.ActivityRetainedScoped
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

@ActivityRetainedScoped
class Repository @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse() {

    fun login(
        studentID: String,
        password: String
    ): Flow<ApiCallResult<LoginResponse>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.login(
                        LoginRequest(
                            studentID,
                            password
                        )
                    )
                }
            )
        }.flowOn(Dispatchers.IO)
    }

    fun getSelfs(
        accessToken: String
    ): Flow<ApiCallResult<List<Self>>> {
        return flow {
            emit(
                safeApiCall {
                    remoteDataSource.getSelfs(
                        accessToken
                    )
                }
            )
        }
    }

}