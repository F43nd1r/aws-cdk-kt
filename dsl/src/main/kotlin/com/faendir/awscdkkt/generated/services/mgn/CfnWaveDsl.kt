package com.faendir.awscdkkt.generated.services.mgn

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.mgn.CfnWave
import software.amazon.awscdk.services.mgn.CfnWaveProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWave(
  id: String,
  props: CfnWaveProps,
  initializer: @AwsCdkDsl CfnWave.() -> Unit = {},
): CfnWave = CfnWave(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWave(id: String, initializer: @AwsCdkDsl CfnWave.Builder.() -> Unit = {}): CfnWave = CfnWave.Builder.create(this, id).apply(initializer).build()
