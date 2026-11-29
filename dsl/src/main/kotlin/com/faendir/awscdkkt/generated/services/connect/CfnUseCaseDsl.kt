package com.faendir.awscdkkt.generated.services.connect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.connect.CfnUseCase
import software.amazon.awscdk.services.connect.CfnUseCaseProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnUseCase(
  id: String,
  props: CfnUseCaseProps,
  initializer: @AwsCdkDsl CfnUseCase.() -> Unit = {},
): CfnUseCase = CfnUseCase(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnUseCase(id: String, initializer: @AwsCdkDsl CfnUseCase.Builder.() -> Unit = {}): CfnUseCase = CfnUseCase.Builder.create(this, id).apply(initializer).build()
