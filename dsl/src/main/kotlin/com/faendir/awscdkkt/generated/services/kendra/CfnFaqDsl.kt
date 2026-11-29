package com.faendir.awscdkkt.generated.services.kendra

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.kendra.CfnFaq
import software.amazon.awscdk.services.kendra.CfnFaqProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnFaq(
  id: String,
  props: CfnFaqProps,
  initializer: @AwsCdkDsl CfnFaq.() -> Unit = {},
): CfnFaq = CfnFaq(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnFaq(id: String, initializer: @AwsCdkDsl CfnFaq.Builder.() -> Unit = {}): CfnFaq = CfnFaq.Builder.create(this, id).apply(initializer).build()
