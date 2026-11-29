package com.faendir.awscdkkt.generated.services.mediatailor

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mediatailor.CfnProgram
import software.amazon.awscdk.services.mediatailor.CfnProgramProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnProgram(
  id: String,
  props: CfnProgramProps,
  initializer: @AwsCdkDsl CfnProgram.() -> Unit = {},
): CfnProgram = CfnProgram(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnProgram(id: String, initializer: @AwsCdkDsl CfnProgram.Builder.() -> Unit = {}): CfnProgram = CfnProgram.Builder.create(this, id).apply(initializer).build()
