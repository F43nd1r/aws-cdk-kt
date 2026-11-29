package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnDHCPOptions
import software.amazon.awscdk.services.ec2.CfnDHCPOptionsProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDHCPOptions(id: String, initializer: @AwsCdkDsl CfnDHCPOptions.() -> Unit = {}): CfnDHCPOptions = CfnDHCPOptions(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDHCPOptions(
  id: String,
  props: CfnDHCPOptionsProps,
  initializer: @AwsCdkDsl CfnDHCPOptions.() -> Unit = {},
): CfnDHCPOptions = CfnDHCPOptions(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDHCPOptions(id: String, initializer: @AwsCdkDsl CfnDHCPOptions.Builder.() -> Unit = {}): CfnDHCPOptions = CfnDHCPOptions.Builder.create(this, id).apply(initializer).build()
