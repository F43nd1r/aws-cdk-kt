package com.faendir.awscdkkt.generated.services.amazonmq

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.amazonmq.CfnConfigurationAssociation
import software.amazon.awscdk.services.amazonmq.CfnConfigurationAssociationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConfigurationAssociation(
  id: String,
  props: CfnConfigurationAssociationProps,
  initializer: @AwsCdkDsl CfnConfigurationAssociation.() -> Unit = {},
): CfnConfigurationAssociation = CfnConfigurationAssociation(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConfigurationAssociation(id: String, initializer: @AwsCdkDsl CfnConfigurationAssociation.Builder.() -> Unit = {}): CfnConfigurationAssociation = CfnConfigurationAssociation.Builder.create(this, id).apply(initializer).build()
