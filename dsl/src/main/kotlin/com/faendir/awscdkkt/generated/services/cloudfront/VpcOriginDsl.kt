package com.faendir.awscdkkt.generated.services.cloudfront

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudfront.VpcOrigin
import software.amazon.awscdk.services.cloudfront.VpcOriginProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.vpcOrigin(
  id: String,
  props: VpcOriginProps,
  initializer: @AwsCdkDsl VpcOrigin.() -> Unit = {},
): VpcOrigin = VpcOrigin(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildVpcOrigin(id: String, initializer: @AwsCdkDsl VpcOrigin.Builder.() -> Unit = {}): VpcOrigin = VpcOrigin.Builder.create(this, id).apply(initializer).build()
