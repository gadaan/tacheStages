package com.example.processor;

import com.example.annotations.Mapper;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.ClassName;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import java.io.IOException;
import java.util.Set;

@SupportedAnnotationTypes("com.example.annotations.Mapper")
@SupportedSourceVersion(SourceVersion.RELEASE_17)
public class MapperProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(Mapper.class)) {
            Mapper mapper = element.getAnnotation(Mapper.class);
            generateMapper(mapper);
        }
        return false;
    }

    private void generateMapper(Mapper mapper) {
        ClassName entity = ClassName.get(mapper.entity());
        ClassName dto = ClassName.get(mapper.dto());

        MethodSpec toDto = MethodSpec.methodBuilder("toDto")
                .addModifiers(javax.lang.model.element.Modifier.PUBLIC)
                .returns(dto)
                .addParameter(entity, "entity")
                .addStatement("if (entity == null) return null")
                .addStatement("$T dto = new $T()", dto, dto)
                .addStatement("dto.setNomComplet(entity.getNom())")
                .addStatement("return dto")
                .build();

        TypeSpec mapperClass = TypeSpec.classBuilder("PatientMapperImpl")
                .addModifiers(javax.lang.model.element.Modifier.PUBLIC)
                .addMethod(toDto)
                .build();

        JavaFile javaFile = JavaFile.builder("com.example.testmapping.mapper", mapperClass)
                .build();

        try {
            javaFile.writeTo(processingEnv.getFiler());
        } catch (IOException e) {
            processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, "Failed to write file: " + e.getMessage());
        }
    }
}
