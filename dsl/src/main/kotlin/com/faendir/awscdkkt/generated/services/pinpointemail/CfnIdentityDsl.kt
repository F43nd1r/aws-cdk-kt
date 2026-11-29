package com.faendir.awscdkkt.generated.services.pinpointemail

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pinpointemail.CfnIdentity
import software.amazon.awscdk.services.pinpointemail.CfnIdentityProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnIdentity(
  id: String,
  props: CfnIdentityProps,
  initializer: @AwsCdkDsl CfnIdentity.() -> Unit = {},
): CfnIdentity = CfnIdentity(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnIdentity(id: String, initializer: @AwsCdkDsl CfnIdentity.Builder.() -> Unit = {}): CfnIdentity = CfnIdentity.Builder.create(this, id).apply(initializer).build()
