package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnWorkteam
import software.amazon.awscdk.services.sagemaker.CfnWorkteamProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWorkteam(
  id: String,
  props: CfnWorkteamProps,
  initializer: @AwsCdkDsl CfnWorkteam.() -> Unit = {},
): CfnWorkteam = CfnWorkteam(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWorkteam(id: String, initializer: @AwsCdkDsl CfnWorkteam.Builder.() -> Unit = {}): CfnWorkteam = CfnWorkteam.Builder.create(this, id).apply(initializer).build()
