package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnModelCard
import software.amazon.awscdk.services.sagemaker.CfnModelCardProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnModelCard(
  id: String,
  props: CfnModelCardProps,
  initializer: @AwsCdkDsl CfnModelCard.() -> Unit = {},
): CfnModelCard = CfnModelCard(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnModelCard(id: String, initializer: @AwsCdkDsl CfnModelCard.Builder.() -> Unit = {}): CfnModelCard = CfnModelCard.Builder.create(this, id).apply(initializer).build()
