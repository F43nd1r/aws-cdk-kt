package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.CallAwsServiceCrossRegion
import software.amazon.awscdk.services.stepfunctions.tasks.CallAwsServiceCrossRegionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.callAwsServiceCrossRegion(
  id: String,
  props: CallAwsServiceCrossRegionProps,
  initializer: @AwsCdkDsl CallAwsServiceCrossRegion.() -> Unit = {},
): CallAwsServiceCrossRegion = CallAwsServiceCrossRegion(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCallAwsServiceCrossRegion(id: String, initializer: @AwsCdkDsl CallAwsServiceCrossRegion.Builder.() -> Unit = {}): CallAwsServiceCrossRegion = CallAwsServiceCrossRegion.Builder.create(this, id).apply(initializer).build()
