package com.faendir.awscdkkt.generated.services.config

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.config.CustomPolicy
import software.amazon.awscdk.services.config.CustomPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.customPolicy(
  id: String,
  props: CustomPolicyProps,
  initializer: @AwsCdkDsl CustomPolicy.() -> Unit = {},
): CustomPolicy = CustomPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCustomPolicy(id: String, initializer: @AwsCdkDsl CustomPolicy.Builder.() -> Unit = {}): CustomPolicy = CustomPolicy.Builder.create(this, id).apply(initializer).build()
