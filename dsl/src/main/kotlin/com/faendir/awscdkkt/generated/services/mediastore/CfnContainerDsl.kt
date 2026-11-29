package com.faendir.awscdkkt.generated.services.mediastore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediastore.CfnContainer
import software.amazon.awscdk.services.mediastore.CfnContainerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnContainer(
  id: String,
  props: CfnContainerProps,
  initializer: @AwsCdkDsl CfnContainer.() -> Unit = {},
): CfnContainer = CfnContainer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnContainer(id: String, initializer: @AwsCdkDsl CfnContainer.Builder.() -> Unit = {}): CfnContainer = CfnContainer.Builder.create(this, id).apply(initializer).build()
