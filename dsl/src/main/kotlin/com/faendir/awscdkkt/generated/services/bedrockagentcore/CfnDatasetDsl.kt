package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnDataset
import software.amazon.awscdk.services.bedrockagentcore.CfnDatasetProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnDataset(
  id: String,
  props: CfnDatasetProps,
  initializer: @AwsCdkDsl CfnDataset.() -> Unit = {},
): CfnDataset = CfnDataset(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnDataset(id: String, initializer: @AwsCdkDsl CfnDataset.Builder.() -> Unit = {}): CfnDataset = CfnDataset.Builder.create(this, id).apply(initializer).build()
