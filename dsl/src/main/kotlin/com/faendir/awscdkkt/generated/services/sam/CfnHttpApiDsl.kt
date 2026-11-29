package com.faendir.awscdkkt.generated.services.sam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sam.CfnHttpApi
import software.amazon.awscdk.services.sam.CfnHttpApiProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHttpApi(id: String, initializer: @AwsCdkDsl CfnHttpApi.() -> Unit = {}): CfnHttpApi = CfnHttpApi(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnHttpApi(
  id: String,
  props: CfnHttpApiProps,
  initializer: @AwsCdkDsl CfnHttpApi.() -> Unit = {},
): CfnHttpApi = CfnHttpApi(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnHttpApi(id: String, initializer: @AwsCdkDsl CfnHttpApi.Builder.() -> Unit = {}): CfnHttpApi = CfnHttpApi.Builder.create(this, id).apply(initializer).build()
