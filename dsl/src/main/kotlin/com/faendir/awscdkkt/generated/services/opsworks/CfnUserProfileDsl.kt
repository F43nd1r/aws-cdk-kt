package com.faendir.awscdkkt.generated.services.opsworks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.opsworks.CfnUserProfile
import software.amazon.awscdk.services.opsworks.CfnUserProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUserProfile(
  id: String,
  props: CfnUserProfileProps,
  initializer: @AwsCdkDsl CfnUserProfile.() -> Unit = {},
): CfnUserProfile = CfnUserProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUserProfile(id: String, initializer: @AwsCdkDsl CfnUserProfile.Builder.() -> Unit = {}): CfnUserProfile = CfnUserProfile.Builder.create(this, id).apply(initializer).build()
