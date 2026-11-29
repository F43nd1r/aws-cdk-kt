package com.faendir.awscdkkt.generated.services.sagemaker

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.sagemaker.CfnWorkforce
import software.amazon.awscdk.services.sagemaker.CfnWorkforceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnWorkforce(
  id: String,
  props: CfnWorkforceProps,
  initializer: @AwsCdkDsl CfnWorkforce.() -> Unit = {},
): CfnWorkforce = CfnWorkforce(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnWorkforce(id: String, initializer: @AwsCdkDsl CfnWorkforce.Builder.() -> Unit = {}): CfnWorkforce = CfnWorkforce.Builder.create(this, id).apply(initializer).build()
