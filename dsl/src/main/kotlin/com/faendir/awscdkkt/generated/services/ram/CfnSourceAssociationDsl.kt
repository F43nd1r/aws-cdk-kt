package com.faendir.awscdkkt.generated.services.ram

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ram.CfnSourceAssociation
import software.amazon.awscdk.services.ram.CfnSourceAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSourceAssociation(
  id: String,
  props: CfnSourceAssociationProps,
  initializer: @AwsCdkDsl CfnSourceAssociation.() -> Unit = {},
): CfnSourceAssociation = CfnSourceAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSourceAssociation(id: String, initializer: @AwsCdkDsl CfnSourceAssociation.Builder.() -> Unit = {}): CfnSourceAssociation = CfnSourceAssociation.Builder.create(this, id).apply(initializer).build()
