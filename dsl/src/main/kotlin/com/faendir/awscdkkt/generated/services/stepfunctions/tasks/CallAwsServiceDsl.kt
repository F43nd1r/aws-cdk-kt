package com.faendir.awscdkkt.generated.services.stepfunctions.tasks

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.tasks.CallAwsService
import software.amazon.awscdk.services.stepfunctions.tasks.CallAwsServiceProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.callAwsService(
  id: String,
  props: CallAwsServiceProps,
  initializer: @AwsCdkDsl CallAwsService.() -> Unit = {},
): CallAwsService = CallAwsService(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCallAwsService(id: String, initializer: @AwsCdkDsl CallAwsService.Builder.() -> Unit = {}): CallAwsService = CallAwsService.Builder.create(this, id).apply(initializer).build()
