package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.CfnVPNConcentrator
import software.amazon.awscdk.services.ec2.CfnVPNConcentratorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnVPNConcentrator(
  id: String,
  props: CfnVPNConcentratorProps,
  initializer: @AwsCdkDsl CfnVPNConcentrator.() -> Unit = {},
): CfnVPNConcentrator = CfnVPNConcentrator(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnVPNConcentrator(id: String, initializer: @AwsCdkDsl CfnVPNConcentrator.Builder.() -> Unit = {}): CfnVPNConcentrator = CfnVPNConcentrator.Builder.create(this, id).apply(initializer).build()
