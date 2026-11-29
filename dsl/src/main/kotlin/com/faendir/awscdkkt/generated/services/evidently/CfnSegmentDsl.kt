package com.faendir.awscdkkt.generated.services.evidently

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.evidently.CfnSegment
import software.amazon.awscdk.services.evidently.CfnSegmentProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSegment(
  id: String,
  props: CfnSegmentProps,
  initializer: @AwsCdkDsl CfnSegment.() -> Unit = {},
): CfnSegment = CfnSegment(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSegment(id: String, initializer: @AwsCdkDsl CfnSegment.Builder.() -> Unit = {}): CfnSegment = CfnSegment.Builder.create(this, id).apply(initializer).build()
