package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnAccessProfile
import software.amazon.awscdk.services.cloudwatch.CfnAccessProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAccessProfile(
  id: String,
  props: CfnAccessProfileProps,
  initializer: @AwsCdkDsl CfnAccessProfile.() -> Unit = {},
): CfnAccessProfile = CfnAccessProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAccessProfile(id: String, initializer: @AwsCdkDsl CfnAccessProfile.Builder.() -> Unit = {}): CfnAccessProfile = CfnAccessProfile.Builder.create(this, id).apply(initializer).build()
