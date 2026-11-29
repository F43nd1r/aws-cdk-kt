package com.faendir.awscdkkt.generated.services.codedeploy

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codedeploy.LambdaApplication
import software.amazon.awscdk.services.codedeploy.LambdaApplicationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.lambdaApplication(id: String, initializer: @AwsCdkDsl LambdaApplication.() -> Unit = {}): LambdaApplication = LambdaApplication(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.lambdaApplication(
  id: String,
  props: LambdaApplicationProps,
  initializer: @AwsCdkDsl LambdaApplication.() -> Unit = {},
): LambdaApplication = LambdaApplication(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildLambdaApplication(id: String, initializer: @AwsCdkDsl LambdaApplication.Builder.() -> Unit = {}): LambdaApplication = LambdaApplication.Builder.create(this, id).apply(initializer).build()
