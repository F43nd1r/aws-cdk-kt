package com.faendir.awscdkkt.generated.services.appsync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appsync.GraphqlApi
import software.amazon.awscdk.services.appsync.GraphqlApiProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.graphqlApi(
  id: String,
  props: GraphqlApiProps,
  initializer: @AwsCdkDsl GraphqlApi.() -> Unit = {},
): GraphqlApi = GraphqlApi(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildGraphqlApi(id: String, initializer: @AwsCdkDsl GraphqlApi.Builder.() -> Unit = {}): GraphqlApi = GraphqlApi.Builder.create(this, id).apply(initializer).build()
