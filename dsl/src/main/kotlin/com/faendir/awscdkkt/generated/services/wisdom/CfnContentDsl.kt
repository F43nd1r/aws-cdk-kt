package com.faendir.awscdkkt.generated.services.wisdom

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.wisdom.CfnContent
import software.amazon.awscdk.services.wisdom.CfnContentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContent(
  id: String,
  props: CfnContentProps,
  initializer: @AwsCdkDsl CfnContent.() -> Unit = {},
): CfnContent = CfnContent(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContent(id: String, initializer: @AwsCdkDsl CfnContent.Builder.() -> Unit = {}): CfnContent = CfnContent.Builder.create(this, id).apply(initializer).build()
