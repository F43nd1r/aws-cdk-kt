package com.faendir.awscdkkt.generated.services.dms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.dms.CfnInstanceProfile
import software.amazon.awscdk.services.dms.CfnInstanceProfileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceProfile(id: String, initializer: @AwsCdkDsl CfnInstanceProfile.() -> Unit = {}): CfnInstanceProfile = CfnInstanceProfile(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnInstanceProfile(
  id: String,
  props: CfnInstanceProfileProps,
  initializer: @AwsCdkDsl CfnInstanceProfile.() -> Unit = {},
): CfnInstanceProfile = CfnInstanceProfile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnInstanceProfile(id: String, initializer: @AwsCdkDsl CfnInstanceProfile.Builder.() -> Unit = {}): CfnInstanceProfile = CfnInstanceProfile.Builder.create(this, id).apply(initializer).build()
