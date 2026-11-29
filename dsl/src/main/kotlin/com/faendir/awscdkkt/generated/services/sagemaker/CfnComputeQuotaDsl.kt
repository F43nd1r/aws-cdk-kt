package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnComputeQuota
import software.amazon.awscdk.services.sagemaker.CfnComputeQuotaProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnComputeQuota(
  id: String,
  props: CfnComputeQuotaProps,
  initializer: @AwsCdkDsl CfnComputeQuota.() -> Unit = {},
): CfnComputeQuota = CfnComputeQuota(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnComputeQuota(id: String, initializer: @AwsCdkDsl CfnComputeQuota.Builder.() -> Unit = {}): CfnComputeQuota = CfnComputeQuota.Builder.create(this, id).apply(initializer).build()
