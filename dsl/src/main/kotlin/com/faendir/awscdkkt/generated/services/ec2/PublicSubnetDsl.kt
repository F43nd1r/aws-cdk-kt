package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.PublicSubnet
import software.amazon.awscdk.services.ec2.PublicSubnetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.publicSubnet(
  id: String,
  props: PublicSubnetProps,
  initializer: @AwsCdkDsl PublicSubnet.() -> Unit = {},
): PublicSubnet = PublicSubnet(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildPublicSubnet(id: String, initializer: @AwsCdkDsl PublicSubnet.Builder.() -> Unit = {}): PublicSubnet = PublicSubnet.Builder.create(this, id).apply(initializer).build()
