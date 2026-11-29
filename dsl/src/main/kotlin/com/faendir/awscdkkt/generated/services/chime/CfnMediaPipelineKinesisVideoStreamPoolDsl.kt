package com.faendir.awscdkkt.generated.services.chime

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.chime.CfnMediaPipelineKinesisVideoStreamPool
import software.amazon.awscdk.services.chime.CfnMediaPipelineKinesisVideoStreamPoolProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnMediaPipelineKinesisVideoStreamPool(
  id: String,
  props: CfnMediaPipelineKinesisVideoStreamPoolProps,
  initializer: @AwsCdkDsl CfnMediaPipelineKinesisVideoStreamPool.() -> Unit = {},
): CfnMediaPipelineKinesisVideoStreamPool = CfnMediaPipelineKinesisVideoStreamPool(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnMediaPipelineKinesisVideoStreamPool(id: String, initializer: @AwsCdkDsl CfnMediaPipelineKinesisVideoStreamPool.Builder.() -> Unit = {}): CfnMediaPipelineKinesisVideoStreamPool = CfnMediaPipelineKinesisVideoStreamPool.Builder.create(this, id).apply(initializer).build()
