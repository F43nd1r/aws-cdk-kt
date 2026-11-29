package com.faendir.awscdkkt.generated.services.cloudwatch

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cloudwatch.CfnAnomalyDetector
import software.amazon.awscdk.services.cloudwatch.CfnAnomalyDetectorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAnomalyDetector(id: String, initializer: @AwsCdkDsl CfnAnomalyDetector.() -> Unit = {}): CfnAnomalyDetector = CfnAnomalyDetector(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnAnomalyDetector(
  id: String,
  props: CfnAnomalyDetectorProps,
  initializer: @AwsCdkDsl CfnAnomalyDetector.() -> Unit = {},
): CfnAnomalyDetector = CfnAnomalyDetector(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnAnomalyDetector(id: String, initializer: @AwsCdkDsl CfnAnomalyDetector.Builder.() -> Unit = {}): CfnAnomalyDetector = CfnAnomalyDetector.Builder.create(this, id).apply(initializer).build()
