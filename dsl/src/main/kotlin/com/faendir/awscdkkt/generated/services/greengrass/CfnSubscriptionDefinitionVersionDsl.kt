package com.faendir.awscdkkt.generated.services.greengrass

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.greengrass.CfnSubscriptionDefinitionVersion
import software.amazon.awscdk.services.greengrass.CfnSubscriptionDefinitionVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubscriptionDefinitionVersion(
  id: String,
  props: CfnSubscriptionDefinitionVersionProps,
  initializer: @AwsCdkDsl CfnSubscriptionDefinitionVersion.() -> Unit = {},
): CfnSubscriptionDefinitionVersion = CfnSubscriptionDefinitionVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubscriptionDefinitionVersion(id: String, initializer: @AwsCdkDsl CfnSubscriptionDefinitionVersion.Builder.() -> Unit = {}): CfnSubscriptionDefinitionVersion = CfnSubscriptionDefinitionVersion.Builder.create(this, id).apply(initializer).build()
