package com.faendir.awscdkkt.generated.services.fms

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.fms.CfnProtocolsList
import software.amazon.awscdk.services.fms.CfnProtocolsListProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnProtocolsList(
  id: String,
  props: CfnProtocolsListProps,
  initializer: @AwsCdkDsl CfnProtocolsList.() -> Unit = {},
): CfnProtocolsList = CfnProtocolsList(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnProtocolsList(id: String, initializer: @AwsCdkDsl CfnProtocolsList.Builder.() -> Unit = {}): CfnProtocolsList = CfnProtocolsList.Builder.create(this, id).apply(initializer).build()
