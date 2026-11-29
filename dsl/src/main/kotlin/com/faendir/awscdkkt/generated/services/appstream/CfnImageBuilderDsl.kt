package com.faendir.awscdkkt.generated.services.appstream

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.appstream.CfnImageBuilder
import software.amazon.awscdk.services.appstream.CfnImageBuilderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnImageBuilder(
  id: String,
  props: CfnImageBuilderProps,
  initializer: @AwsCdkDsl CfnImageBuilder.() -> Unit = {},
): CfnImageBuilder = CfnImageBuilder(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnImageBuilder(id: String, initializer: @AwsCdkDsl CfnImageBuilder.Builder.() -> Unit = {}): CfnImageBuilder = CfnImageBuilder.Builder.create(this, id).apply(initializer).build()
