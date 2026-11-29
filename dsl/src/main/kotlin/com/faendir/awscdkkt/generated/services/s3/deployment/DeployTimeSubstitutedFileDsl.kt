package com.faendir.awscdkkt.generated.services.s3.deployment

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3.deployment.DeployTimeSubstitutedFile
import software.amazon.awscdk.services.s3.deployment.DeployTimeSubstitutedFileProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.deployTimeSubstitutedFile(
  id: String,
  props: DeployTimeSubstitutedFileProps,
  initializer: @AwsCdkDsl DeployTimeSubstitutedFile.() -> Unit = {},
): DeployTimeSubstitutedFile = DeployTimeSubstitutedFile(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildDeployTimeSubstitutedFile(id: String, initializer: @AwsCdkDsl DeployTimeSubstitutedFile.Builder.() -> Unit = {}): DeployTimeSubstitutedFile = DeployTimeSubstitutedFile.Builder.create(this, id).apply(initializer).build()
