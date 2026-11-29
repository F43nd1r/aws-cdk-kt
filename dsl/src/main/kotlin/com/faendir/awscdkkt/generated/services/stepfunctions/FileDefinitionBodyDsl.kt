package com.faendir.awscdkkt.generated.services.stepfunctions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.stepfunctions.FileDefinitionBody

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildFileDefinitionBody(path: String, initializer: @AwsCdkDsl FileDefinitionBody.Builder.() -> Unit = {}): FileDefinitionBody = FileDefinitionBody.Builder.create(path).apply(initializer).build()
