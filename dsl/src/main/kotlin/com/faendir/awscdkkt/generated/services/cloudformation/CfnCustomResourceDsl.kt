package com.faendir.awscdkkt.generated.services.cloudformation

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudformation.CfnCustomResource
import software.amazon.awscdk.services.cloudformation.CfnCustomResourceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnCustomResource(
  id: String,
  props: CfnCustomResourceProps,
  initializer: @AwsCdkDsl CfnCustomResource.() -> Unit = {},
): CfnCustomResource = CfnCustomResource(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnCustomResource(id: String, initializer: @AwsCdkDsl CfnCustomResource.Builder.() -> Unit = {}): CfnCustomResource = CfnCustomResource.Builder.create(this, id).apply(initializer).build()
