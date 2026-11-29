package com.faendir.awscdkkt.generated.services.greengrass

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.greengrass.CfnCoreDefinitionVersion
import software.amazon.awscdk.services.greengrass.CfnCoreDefinitionVersionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCoreDefinitionVersion(
  id: String,
  props: CfnCoreDefinitionVersionProps,
  initializer: @AwsCdkDsl CfnCoreDefinitionVersion.() -> Unit = {},
): CfnCoreDefinitionVersion = CfnCoreDefinitionVersion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCoreDefinitionVersion(id: String, initializer: @AwsCdkDsl CfnCoreDefinitionVersion.Builder.() -> Unit = {}): CfnCoreDefinitionVersion = CfnCoreDefinitionVersion.Builder.create(this, id).apply(initializer).build()
