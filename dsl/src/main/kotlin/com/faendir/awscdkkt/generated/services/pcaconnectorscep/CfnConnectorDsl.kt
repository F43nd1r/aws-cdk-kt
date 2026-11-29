package com.faendir.awscdkkt.generated.services.pcaconnectorscep

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.pcaconnectorscep.CfnConnector
import software.amazon.awscdk.services.pcaconnectorscep.CfnConnectorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConnector(
  id: String,
  props: CfnConnectorProps,
  initializer: @AwsCdkDsl CfnConnector.() -> Unit = {},
): CfnConnector = CfnConnector(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConnector(id: String, initializer: @AwsCdkDsl CfnConnector.Builder.() -> Unit = {}): CfnConnector = CfnConnector.Builder.create(this, id).apply(initializer).build()
