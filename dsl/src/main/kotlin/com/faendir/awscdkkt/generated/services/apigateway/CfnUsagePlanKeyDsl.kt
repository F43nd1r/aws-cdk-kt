package com.faendir.awscdkkt.generated.services.apigateway

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.apigateway.CfnUsagePlanKey
import software.amazon.awscdk.services.apigateway.CfnUsagePlanKeyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUsagePlanKey(
  id: String,
  props: CfnUsagePlanKeyProps,
  initializer: @AwsCdkDsl CfnUsagePlanKey.() -> Unit = {},
): CfnUsagePlanKey = CfnUsagePlanKey(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUsagePlanKey(id: String, initializer: @AwsCdkDsl CfnUsagePlanKey.Builder.() -> Unit = {}): CfnUsagePlanKey = CfnUsagePlanKey.Builder.create(this, id).apply(initializer).build()
