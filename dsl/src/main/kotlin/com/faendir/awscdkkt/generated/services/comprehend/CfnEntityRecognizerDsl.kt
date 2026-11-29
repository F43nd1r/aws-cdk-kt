package com.faendir.awscdkkt.generated.services.comprehend

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.comprehend.CfnEntityRecognizer
import software.amazon.awscdk.services.comprehend.CfnEntityRecognizerProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnEntityRecognizer(
  id: String,
  props: CfnEntityRecognizerProps,
  initializer: @AwsCdkDsl CfnEntityRecognizer.() -> Unit = {},
): CfnEntityRecognizer = CfnEntityRecognizer(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnEntityRecognizer(id: String, initializer: @AwsCdkDsl CfnEntityRecognizer.Builder.() -> Unit = {}): CfnEntityRecognizer = CfnEntityRecognizer.Builder.create(this, id).apply(initializer).build()
