package com.rmblack.selfyar.repository

import com.rmblack.selfyar.network.api.BaseApiResponse
import com.rmblack.selfyar.network.datasource.RemoteDataSource
import dagger.hilt.android.scopes.ActivityRetainedScoped
import javax.inject.Inject

@ActivityRetainedScoped
class Repository @Inject constructor(remoteDataSource: RemoteDataSource) : BaseApiResponse() {

    // TODO use BaseApiResponse and RemoteDataSource to fetch needed data from server.

}