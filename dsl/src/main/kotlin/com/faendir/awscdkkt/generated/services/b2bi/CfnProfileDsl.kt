package com.faendir.awscdkkt.generated.services.b2bi

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.b2bi.CfnProfile
import software.amazon.awscdk.services.b2bi.CfnProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnProfile(
  id: String,
  props: CfnProfileProps,
  initializer: @AwsCdkDsl CfnProfile.() -> Unit = {},
): CfnProfile = CfnProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnProfile(id: String, initializer: @AwsCdkDsl CfnProfile.Builder.() -> Unit = {}): CfnProfile = CfnProfile.Builder.create(this, id).apply(initializer).build()
