package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.CfnRegistry
import software.amazon.awscdk.services.glue.CfnRegistryProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRegistry(
  id: String,
  props: CfnRegistryProps,
  initializer: @AwsCdkDsl CfnRegistry.() -> Unit = {},
): CfnRegistry = CfnRegistry(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRegistry(id: String, initializer: @AwsCdkDsl CfnRegistry.Builder.() -> Unit = {}): CfnRegistry = CfnRegistry.Builder.create(this, id).apply(initializer).build()
